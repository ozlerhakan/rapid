/**
 * Created by hakan on 15/02/2017.
 */
import React from 'react';
import data from './data';
import * as filters from './filter';
import styles from './styles';

class TreeView extends React.Component {
    constructor(props) {
        super(props);
        this.state = {data};
        this.onToggle = this.onToggle.bind(this);
    }

    onToggle(node, toggled) {
        if (this.state.cursor) {
            let temp = this.state.cursor;
            temp.active = false;
            this.setState({cursor:temp})
        }
        node.active = true;
        if (node.children) {
            node.toggled = toggled;
        }
        this.setState({cursor: node});

        if(node.example){
            this.props.commandSelected(node);
        }
    }

    onFilterMouseUp(e) {
        const filter = e.target.value.trim();
        if (!filter) {
            return this.setState({data});
        }
        let filtered = filters.filterTree(data, filter);
        filtered = filters.expandFilteredNodes(filtered, filter);
        this.setState({data: filtered});
    }

    renderNode(node, key) {
        return <li key={key}>
            <div className={'tree-node' + (node.active ? ' active' : '')}
                 onClick={() => this.onToggle(node, !node.toggled)}>
                {node.children && <span className={'tree-arrow' + (node.toggled ? ' open' : '')}/>}
                {node.name}
            </div>
            {node.children && node.toggled && <ul>{node.children.map((child, i) => this.renderNode(child, i))}</ul>}
        </li>;
    }

    render() {
        return (
            <div>
                <div style={styles.searchBox}>
                    <div className="input-group">
                        <span className="input-group-text">
                            <svg width="14" height="14" viewBox="0 0 16 16" fill="none" stroke="currentColor"
                                 strokeWidth="2">
                                <circle cx="6.5" cy="6.5" r="5"/>
                                <path d="M10.5 10.5L15 15"/>
                            </svg>
                        </span>
                        <input type="text"
                               className="form-control"
                               placeholder="Search..."
                               onKeyUp={this.onFilterMouseUp.bind(this)}
                        />
                    </div>
                </div>
                <ul className="tree">{this.renderNode(this.state.data, 0)}</ul>
            </div>
        );
    }
}

export default TreeView;