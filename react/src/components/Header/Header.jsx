/**
 * Created by hakan on 12/02/2017.
 */
import React from 'react'

class Header extends React.Component {

    constructor(props) {
        super(props);
        this.state = {open: false};
        this.handleRun = this.handleRun.bind(this);
        this.closeMenu = this.closeMenu.bind(this);
    }

    handleRun() {
        this.props.onPlay();
    }

    closeMenu(e) {
        if (!this.dropdown.contains(e.target)) this.setState({open: false});
    }

    componentDidMount() {
        document.addEventListener('mousedown', this.closeMenu);
    }

    componentWillUnmount() {
        document.removeEventListener('mousedown', this.closeMenu);
    }

    render() {
        return <nav className="navbar navbar-expand">
            <span className="navbar-brand">Rapid Dashboard</span>
            <ul className="navbar-nav">
                <li className="nav-item dropdown" ref={(i) => this.dropdown = i}>
                    <button className="nav-link dropdown-toggle"
                            onClick={() => this.setState({open: !this.state.open})}>API References</button>
                    <ul className={'dropdown-menu' + (this.state.open ? ' show' : '')}
                        onClick={() => this.setState({open: false})}>
                        <li><a className="dropdown-item" href="https://docs.docker.com/reference/api/engine/"
                               target="_blank">Docker Engine API</a></li>
                        <li><hr className="dropdown-divider"/></li>
                        <li><a className="dropdown-item" href="https://docs.docker.com/reference/api/engine/latest/"
                               target="_blank">Latest reference</a></li>
                    </ul>
                </li>
                <li className="nav-item">
                    <button className="nav-link play" title="Click to send the selected content"
                            onClick={this.handleRun}>
                        <svg width="18" height="18" viewBox="0 0 16 16">
                            <path d="M3 1.5v13l11-6.5z"/>
                        </svg>
                    </button>
                </li>
            </ul>
        </nav>;
    }
}

export default Header;
